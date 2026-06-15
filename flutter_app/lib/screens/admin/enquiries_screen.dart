import 'package:flutter/material.dart';
import '../../data/mock_data.dart';
import '../../theme/app_theme.dart';
import '../../widgets/common.dart';

class EnquiriesScreen extends StatelessWidget {
  const EnquiriesScreen({super.key});

  Color _statusColor(String s) => switch (s) {
        'New' => AppColors.blue,
        'Follow-up' => AppColors.amber,
        'Converted' => AppColors.green,
        _ => AppColors.inkSoft,
      };

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: Colors.transparent,
      floatingActionButton: FloatingActionButton.extended(
        onPressed: () => demoToast(context, 'Add a new enquiry'),
        backgroundColor: AppColors.primary,
        icon: const Icon(Icons.add, color: Colors.white),
        label: const Text('New', style: TextStyle(color: Colors.white, fontWeight: FontWeight.w700)),
      ),
      body: ListView(
        padding: const EdgeInsets.fromLTRB(20, 16, 20, 90),
        children: [
          Text('Enquiries',
              style: Theme.of(context).textTheme.headlineSmall?.copyWith(fontWeight: FontWeight.w800)),
          const SizedBox(height: 14),
          Row(
            children: [
              Expanded(child: _summary('New', '8', AppColors.blue)),
              const SizedBox(width: 10),
              Expanded(child: _summary('Follow-up', '11', AppColors.amber)),
              const SizedBox(width: 10),
              Expanded(child: _summary('Converted', '4', AppColors.green)),
            ],
          ),
          const SizedBox(height: 18),
          ...Mock.enquiries.map((e) => Padding(
                padding: const EdgeInsets.only(bottom: 12),
                child: SoftCard(
                  child: Row(
                    children: [
                      Avatar(e.name.split(' ').map((x) => x[0]).take(2).join(),
                          size: 46, gradient: AppColors.heroGradient),
                      const SizedBox(width: 14),
                      Expanded(
                        child: Column(
                          crossAxisAlignment: CrossAxisAlignment.start,
                          children: [
                            Row(
                              children: [
                                Expanded(
                                  child: Text(e.name,
                                      style: const TextStyle(fontWeight: FontWeight.w700, fontSize: 14.5)),
                                ),
                                StatusPill(e.status, _statusColor(e.status)),
                              ],
                            ),
                            const SizedBox(height: 3),
                            Text(e.course, style: const TextStyle(color: AppColors.inkSoft, fontSize: 12.5)),
                            const SizedBox(height: 8),
                            Row(
                              children: [
                                const Icon(Icons.phone_outlined, size: 14, color: AppColors.inkSoft),
                                const SizedBox(width: 5),
                                Text(e.phone, style: const TextStyle(color: AppColors.inkSoft, fontSize: 12)),
                                const Spacer(),
                                Text(e.time, style: const TextStyle(color: AppColors.inkSoft, fontSize: 11.5)),
                              ],
                            ),
                          ],
                        ),
                      ),
                    ],
                  ),
                ),
              )),
        ],
      ),
    );
  }

  Widget _summary(String label, String value, Color color) => Container(
        padding: const EdgeInsets.symmetric(vertical: 14),
        decoration: BoxDecoration(
          color: color.withOpacity(0.1),
          borderRadius: BorderRadius.circular(16),
        ),
        child: Column(
          children: [
            Text(value, style: TextStyle(color: color, fontWeight: FontWeight.w800, fontSize: 20)),
            const SizedBox(height: 2),
            Text(label, style: TextStyle(color: color, fontSize: 11.5, fontWeight: FontWeight.w600)),
          ],
        ),
      );
}
