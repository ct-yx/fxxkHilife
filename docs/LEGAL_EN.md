# NexAudio Legal, Privacy, and Use Boundaries

**Version 1.0 · Effective date: 2026-11-29**

This document describes the use boundaries, privacy practices, and liability terms for NexAudio (the “Project”). It is not legal advice for any particular facts. Mandatory law in your jurisdiction prevails over any conflicting term. By downloading, installing, running, modifying, redistributing, or submitting material to the Project, you agree to follow this document, the Project license, and applicable third-party licenses to the extent permitted by law.

## 1. Project identity

NexAudio is a community-maintained third-party Android multi-vendor controller intended to research and implement interoperability with selected HUAWEI FreeBuds and HONOR Earbuds devices. The Project is not affiliated with, authorized, sponsored, endorsed, or supported by HUAWEI, HONOR, Huawei Device, Honor Device, OpenFreebuds, or any related manufacturer.

“HUAWEI,” “FreeBuds,” “HONOR,” “Earbuds,” and other product, company, and service names belong to their respective owners. The Project uses those names only to identify compatibility targets and grants no trademark, brand, firmware, design, or vendor-service rights.

## 2. Project and third-party licenses

Unless a file contains a different license or copyright notice, original source code in this repository is released under the **GNU General Public License, version 3 or any later version (GPL-3.0-or-later)** in the repository root. GPL permits copying, study, modification, redistribution, and paid redistribution when its conditions are met. Distributors must preserve notices, mark modifications, provide corresponding source, and satisfy the other GPL obligations. A separate “non-commercial only” sentence cannot remove rights granted by the GPL.

Third-party material remains subject to its own terms:

- `reference/openfreebuds/` is a versioned OpenFreebuds research snapshot under GPL-3.0. It is currently outside the Android Gradle source sets, is not compiled into the APK, and is not loaded at runtime.
- `flutter_ui/vendor/prism_ui/` and code identified in its NOTICE are covered by their applicable GPL-3.0, Apache-2.0, MIT, BSD-3-Clause, and other notices.
- Icons, fonts, examples, media, and other assets may have separate attribution or distribution requirements; read their source files and the in-app attribution information before redistribution.

The GPL does not grant vendor trademarks, device firmware, patent, cloud-account, or third-party-data rights. If identifiable code from the research snapshot is copied, compiled, linked, or distributed in a production build, the overall license, modification-marking, corresponding-source, and notice obligations must be reviewed again.

## 3. Protocol research, reverse engineering, and lawful use

The Project’s protocol implementation is maintained as a separate Android implementation informed by public interoperability research, public code, device behavior, and test logs. Use the Project only with devices you own or are expressly authorized to operate. Do not use it to:

- bypass access controls, digital-rights protection, account permissions, or vendor security mechanisms;
- access, control, or read a device, network, account, or data without authorization;
- conduct unauthorized scanning, intrusion, theft, monitoring, fraud, or other unlawful activity;
- send commands that may damage a device, disrupt another person’s service, or violate vendor terms;
- violate local laws on reverse engineering, computer access, radio communications, privacy, export control, or consumer protection.

Interoperability, research exceptions, and fair-use rules differ by jurisdiction. You are responsible for confirming that your device, conduct, distribution method, and use case are lawful; the Project does not obtain vendor or third-party authorization for you.

## 4. Bluetooth, firmware, system, and personal safety risks

The app uses Android Bluetooth/RFCOMM/SPP and may write ANC, gesture, low-latency, sound-quality, dual-device, and other settings. Results vary with firmware, region, phone, ROM, Bluetooth stack, and device state. Disconnects, inconsistent settings, lost pairing, audio interruption, battery drain, heat, data loss, or an unusable device may occur.

Test at a safe volume and in a controlled environment. Do not depend on the Project while driving, cycling, in medical or industrial work, for alarms, or in any situation that requires continuous hearing or reliable communication. Do not treat it as a firmware-upgrade, rescue, life-safety, medical, or critical-infrastructure tool. Back up settings, retain the vendor recovery path, and stop using or disconnect the device if it behaves unexpectedly.

## 5. Permissions, updates, installation, and sources

The app may request Bluetooth scan/connect, legacy location on older Android versions, foreground service, notification, boot-start, network, and APK-install permissions. Refusing or revoking a permission disables the related feature; Android, the device maker, or security policy may impose additional background-connection limits.

Core Bluetooth control is designed to work offline. When update checking, downloading, or installation is enabled, the app requests update metadata and GitHub release resources over HTTPS from project-controlled or release hosts. The current allow-list includes `ct-yx.github.io`, `github.com`, `api.github.com`, `objects.githubusercontent.com`, and `release-assets.githubusercontent.com`. Downloads are checked against the manifest’s SHA-256, package name, version, and signature before Android is asked to confirm installation. A successful check does not mean that a release is suitable for your device and does not replace your judgment about source, permissions, or changes.

Obtain packages only from the repository or trusted release channels. Do not install unknown, modified, re-signed, or unrelated-permission APKs. Sideloading, rollback, upgrade, and uninstall can change settings or system behavior.

## 6. Data processing, logs, and crash reports

As of the effective date, the Project has no account system and does not design for automatic telemetry or automatic crash-report upload. Behavior can change between releases; the source and release notes describe the current implementation.

Diagnostic logs and the latest uncaught exception are stored in the app’s private storage or cache and are not uploaded merely because a report is generated. When you choose “Share logs,” Android gives the text file to a third-party app selected by you. From that point, the data may be copied, forwarded, cloud-synced, or processed under that third party’s policy; the Project cannot control its retention or access.

A report may contain:

- app version, timestamps, thread names, and exception stacks;
- earbud name, model, firmware version, Bluetooth address, endpoint, connection-attempt identifier, and state;
- connection phases, property values, errors, and system-returned content;
- RFCOMM/SPP TX/RX hexadecimal frames only when you explicitly enable raw-frame debugging.

Review and redact reports before sharing, especially complete MAC addresses, serial numbers, device names, paths, account identifiers, location clues, personal information, and third-party content. Do not send passwords, tokens, private keys, identity documents, or unrelated sensitive material to Issues, QQ, email, or another platform. The Project does not promise confidentiality, deletion, or responsibility for a third party’s processing merely because you shared a report.

## 7. QQ group and feedback channels

QQ group: **1158933825**. It is intended for usage discussion, crash reports, compatibility feedback, and feature requests. QQ is a third-party platform. Group chats, files, nicknames, avatars, IP/device information, and message history are controlled by Tencent and group members; the Project does not guarantee privacy, availability, continuity, or accuracy there.

Follow Tencent’s rules and applicable law. Do not post the sensitive material described above, malicious files, unlawful content, or another person’s personal information. Group advice and troubleshooting conclusions are not official support or a safety guarantee; urgent issues should use the vendor’s and Android’s formal support channels.

## 8. User submissions and feedback license

Before submitting logs, code, patches, images, text, test results, model information, or feature requests through GitHub Issues, Pull Requests, QQ, email, or another Project channel, confirm that you have the required rights and that the material does not breach confidentiality or contain unauthorized third-party personal information or trade secrets.

Without changing your existing rights, you grant the Project maintainers a worldwide, non-exclusive, royalty-free, sublicensable license to receive, reproduce, analyze, modify, merge, publish, and retain those materials for development, testing, troubleshooting, documentation, and distribution. The Project may remove identifying data, decline to use material, or archive public feedback. It does not promise to adopt, answer, retain, or delete any submission. If you do not want material to be public or used in Project development, do not submit it, or state the acceptable scope before submitting.

## 9. Prohibited uses

Except as allowed by the licenses and applicable law, do not use the Project for unlawful or infringing activity, unauthorized access, malware, harassment, fraud, security-control evasion, radio interference, personal-safety hazards, or violations of third-party terms. Do not remove license, copyright, attribution, modification, or safety notices, or present the Project or a modified version as official software.

## 10. Disclaimer of warranties

To the maximum extent permitted by applicable law, the Project is provided “as is” and “as available,” without express or implied warranties, including merchantability, fitness for a particular purpose, non-infringement, accuracy, continuous availability, error-free operation, absence of malicious code, compatibility, data integrity, and security. The Project does not promise that any model, firmware, region, ROM, or Android version will connect or support every feature, or that update metadata, downloads, Issues, QQ, or third-party links will remain available.

## 11. Limitation of liability and indemnity

To the maximum extent permitted by applicable law, the authors, maintainers, contributors, licensors, and distribution channels are not liable for indirect, incidental, special, punitive, or consequential damages, or for lost profits, revenue, data, privacy, goodwill, equipment, or business interruption, arising from downloading, installing, running, modifying, redistributing, connecting a device, writing settings, sharing logs, updating, or being unable to use the Project, even if advised that such damage was possible.

To the extent permitted by law, you will defend, indemnify, and hold harmless the authors, maintainers, and contributors from claims, losses, costs, and reasonable legal fees arising from your unlawful use, unauthorized access to a device or data, breach of a license or third-party term, infringement of another person’s rights, or submitted material. These limitations do not exclude mandatory liability for intentional misconduct, gross negligence, consumer rights, personal injury, or any other liability that law does not permit to be excluded.

## 12. Changes, severability, and contact

The Project may update this document as the release, license, features, or law changes, with a new version and effective date in the repository, project home, or release notes. Continuing to use a later version means accepting its updated boundaries; if you disagree, stop using it and handle existing copies as required by the applicable license.

If any term is held invalid or unenforceable, the remaining terms continue and the affected term should be enforced as closely as law permits to its original purpose. Failure to exercise a right promptly is not a permanent waiver. For source, licensing, vulnerability, or privacy questions, use the [GitHub repository](https://github.com/ct-yx/fxxkHilife) Issues or discussion channels.

## 13. Governing law and disputes

Nothing in this document excludes mandatory consumer-protection, privacy, data-access, product-safety, or other non-waivable rights in your jurisdiction, or attempts to change mandatory rules on reverse engineering, interoperability, radio communications, or open-source licenses. A dispute should be handled by a court or dispute-resolution body with jurisdiction under the applicable law. No term should be read as requiring you to waive a jurisdiction, remedy, or procedural right that law does not permit you to waive.

Related files: [`LICENSE`](../LICENSE), [`THIRD_PARTY_NOTICES.md`](../THIRD_PARTY_NOTICES.md), and [`LEGAL.md`](./LEGAL.md).
