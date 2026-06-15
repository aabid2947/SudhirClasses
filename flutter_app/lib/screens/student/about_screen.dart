import 'package:flutter/material.dart';
import '../../theme/app_theme.dart';
import '../../widgets/common.dart';

class AboutScreen extends StatelessWidget {
  const AboutScreen({super.key});

  @override
  Widget build(BuildContext context) {
    return FeatureScaffold(
      title: 'About Institute',
      body: ListView(
        padding: const EdgeInsets.fromLTRB(20, 12, 20, 28),
        children: [
          Container(
            padding: const EdgeInsets.all(22),
            decoration: BoxDecoration(
              gradient: const LinearGradient(colors: AppColors.heroGradient),
              borderRadius: BorderRadius.circular(22),
            ),
            child: Column(
              children: [
                Container(
                  width: 72,
                  height: 72,
                  decoration: BoxDecoration(color: Colors.white, borderRadius: BorderRadius.circular(22)),
                  child: const Icon(Icons.school_rounded, color: AppColors.primary, size: 40),
                ),
                const SizedBox(height: 14),
                const Text('Sudhir Classes',
                    style: TextStyle(color: Colors.white, fontSize: 22, fontWeight: FontWeight.w800)),
                const SizedBox(height: 4),
                Text('Shaping futures since 1998',
                    style: TextStyle(color: Colors.white.withOpacity(0.9), fontSize: 13)),
              ],
            ),
          ),
          const SizedBox(height: 20),
          Row(
            children: [
              Expanded(child: _stat('25+', 'Years')),
              const SizedBox(width: 12),
              Expanded(child: _stat('12k+', 'Alumni')),
              const SizedBox(width: 12),
              Expanded(child: _stat('60+', 'Faculty')),
            ],
          ),
          const SizedBox(height: 8),
          const SectionHeader('Our story'),
          const SoftCard(
            child: Text(
              'Sudhir Classes is a premier coaching institute for Science and Commerce '
              'students preparing for board and competitive examinations. With experienced '
              'faculty, structured study material and a focus on conceptual clarity, we have '
              'helped thousands of students achieve their goals.',
              style: TextStyle(height: 1.5, fontSize: 13.5, color: AppColors.ink),
            ),
          ),
          const SizedBox(height: 8),
          const SectionHeader('Reach us'),
          _contact(Icons.location_on_outlined, 'Address', 'FC Road, Pune, Maharashtra 411005'),
          const SizedBox(height: 12),
          _contact(Icons.phone_outlined, 'Phone', '+91 20 1234 5678'),
          const SizedBox(height: 12),
          _contact(Icons.email_outlined, 'Email', 'info@sudhirclasses.in'),
          const SizedBox(height: 24),
          Center(
            child: Text('App version 3.0 · Revamp demo',
                style: TextStyle(color: AppColors.inkSoft, fontSize: 12)),
          ),
        ],
      ),
    );
  }

  Widget _stat(String value, String label) => SoftCard(
        padding: const EdgeInsets.symmetric(vertical: 18),
        child: Column(
          children: [
            Text(value, style: const TextStyle(fontSize: 22, fontWeight: FontWeight.w800, color: AppColors.primary)),
            const SizedBox(height: 2),
            Text(label, style: const TextStyle(color: AppColors.inkSoft, fontSize: 12)),
          ],
        ),
      );

  Widget _contact(IconData icon, String label, String value) => SoftCard(
        child: Row(
          children: [
            Container(
              width: 44,
              height: 44,
              decoration: BoxDecoration(color: AppColors.primarySoft, borderRadius: BorderRadius.circular(14)),
              child: Icon(icon, color: AppColors.primary, size: 22),
            ),
            const SizedBox(width: 14),
            Expanded(
              child: Column(
                crossAxisAlignment: CrossAxisAlignment.start,
                children: [
                  Text(label, style: const TextStyle(color: AppColors.inkSoft, fontSize: 12)),
                  const SizedBox(height: 2),
                  Text(value, style: const TextStyle(fontWeight: FontWeight.w600, fontSize: 13.5)),
                ],
              ),
            ),
          ],
        ),
      );
}
