import 'package:flutter/material.dart';
import '../../data/mock_data.dart';
import '../../theme/app_theme.dart';
import '../../widgets/common.dart';

class HomeworkRemarkScreen extends StatelessWidget {
  const HomeworkRemarkScreen({super.key});

  @override
  Widget build(BuildContext context) {
    final roster = Mock.classRoster();
    return DefaultTabController(
      length: 2,
      child: Scaffold(
        appBar: AppBar(
          title: const Text('Homework & Remarks'),
          bottom: const TabBar(
            labelColor: AppColors.primary,
            unselectedLabelColor: AppColors.inkSoft,
            indicatorColor: AppColors.primary,
            indicatorSize: TabBarIndicatorSize.label,
            labelStyle: TextStyle(fontWeight: FontWeight.w700),
            tabs: [Tab(text: 'Submissions'), Tab(text: 'Assign')],
          ),
        ),
        body: TabBarView(
          children: [
            ListView.separated(
              padding: const EdgeInsets.fromLTRB(20, 16, 20, 28),
              itemCount: roster.length,
              separatorBuilder: (_, __) => const SizedBox(height: 10),
              itemBuilder: (_, i) {
                final s = roster[i];
                final submitted = i % 3 != 0;
                return SoftCard(
                  child: Row(
                    children: [
                      Avatar(s.name.split(' ').map((e) => e[0]).take(2).join(),
                          size: 40, gradient: AppColors.violetGradient),
                      const SizedBox(width: 12),
                      Expanded(
                        child: Column(
                          crossAxisAlignment: CrossAxisAlignment.start,
                          children: [
                            Text(s.name, style: const TextStyle(fontWeight: FontWeight.w700, fontSize: 14)),
                            Text('Rotational dynamics',
                                style: const TextStyle(color: AppColors.inkSoft, fontSize: 12)),
                          ],
                        ),
                      ),
                      submitted
                          ? GestureDetector(
                              onTap: () => demoToast(context, 'Add remark for ${s.name}'),
                              child: const StatusPill('Review', AppColors.primary))
                          : const StatusPill('Pending', AppColors.accent),
                    ],
                  ),
                );
              },
            ),
            _assignTab(context),
          ],
        ),
      ),
    );
  }

  Widget _assignTab(BuildContext context) {
    return ListView(
      padding: const EdgeInsets.fromLTRB(20, 20, 20, 28),
      children: [
        const Text('Class', style: TextStyle(fontWeight: FontWeight.w700)),
        const SizedBox(height: 8),
        const SoftCard(child: Row(children: [Icon(Icons.class_outlined, color: AppColors.inkSoft), SizedBox(width: 12), Text('Maths · Class XII-A')])),
        const SizedBox(height: 16),
        const Text('Title', style: TextStyle(fontWeight: FontWeight.w700)),
        const SizedBox(height: 8),
        const TextField(decoration: InputDecoration(hintText: 'e.g. Integration worksheet 3')),
        const SizedBox(height: 16),
        const Text('Description', style: TextStyle(fontWeight: FontWeight.w700)),
        const SizedBox(height: 8),
        const TextField(maxLines: 4, decoration: InputDecoration(hintText: 'Instructions for students…')),
        const SizedBox(height: 16),
        Row(
          children: [
            Expanded(
              child: OutlinedButton.icon(
                onPressed: () => demoToast(context, 'Attach a file'),
                icon: const Icon(Icons.attach_file),
                label: const Text('Attach'),
                style: OutlinedButton.styleFrom(
                  foregroundColor: AppColors.primary,
                  side: const BorderSide(color: AppColors.line),
                  padding: const EdgeInsets.symmetric(vertical: 15),
                  shape: RoundedRectangleBorder(borderRadius: BorderRadius.circular(16)),
                ),
              ),
            ),
            const SizedBox(width: 12),
            Expanded(
              child: ElevatedButton(
                onPressed: () => demoToast(context, 'Homework assigned'),
                child: const Text('Assign'),
              ),
            ),
          ],
        ),
      ],
    );
  }
}
