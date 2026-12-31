#include <jni.h>
#include <string>

extern "C" JNIEXPORT jstring JNICALL
Java_com_labtech_autoplanning_MainActivity_stringFromJNI(
        JNIEnv* env,
        jobject /* this */) {
    std::string hello = "Hello from C++";
    return env->NewStringUTF(hello.c_str());

    }
#include <algorithm>
#include <numeric>
#include <tuple>
#include <vector>

    extern "C" JNIEXPORT jlongArray JNICALL
    Java_com_labtech_autoplanning_domain_RegroupementNatif_regrouper(
            JNIEnv* env, jobject, jintArray garages, jlongArray dates, jint fenetreJours) {
        jsize n = env->GetArrayLength(dates);
        std::vector<jint> g(n);
        std::vector<jlong> d(n);
        env->GetIntArrayRegion(garages, 0, n, g.data());
        env->GetLongArrayRegion(dates, 0, n, d.data());

        std::vector<jsize> ordre(n);
        std::iota(ordre.begin(), ordre.end(), 0);
        std::sort(ordre.begin(), ordre.end(), [&](jsize a, jsize b) {
            return std::tie(g[a], d[a]) < std::tie(g[b], d[b]);
        });

        std::vector<jlong> resultat(n);
        jlong fenetre = fenetreJours * 86400000LL;
        jlong debut = 0;
        jint garage = 0;
        bool premier = true;
        for (jsize i : ordre) {
            if (premier || g[i] != garage || d[i] - debut > fenetre) {
                premier = false;
                garage = g[i];
                debut = d[i];
            }
            resultat[i] = debut;
        }

        jlongArray sortie = env->NewLongArray(n);
        env->SetLongArrayRegion(sortie, 0, n, resultat.data());
        return sortie;
    }
