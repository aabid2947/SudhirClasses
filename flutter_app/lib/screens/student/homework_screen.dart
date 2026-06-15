import 'package:flutter/material.dart';
import '../../data/mock_data.dart';
import '../../data/models.dart';
import '../../theme/app_theme.dart';
import '../../widgets/common.dart';

class HomeworkScreen extends StatelessWidget {
  const HomeworkScreen({super.key});

  @override
  Widget build(BuildContext context) {
    final all = Mock.homework();
    final pending = all.where((h) => !h.done).toList();
    final done = all.where((h) => h.done).toList();

    return DefaultTabController(
      length: 2,
      child: Scaffold(
        appBar: AppBar(
          title: const Text('Homework'),
          bottom: TabBar(
            labelColor: AppColors.primary,
            unselectedLabelColor: AppColors.inkSoft,
            indicatorColor: AppColors.primary,
            indicatorSize: TabBarIndicatorSize.label,
            labelStyle: const TextStyle(fontWeight: FontWeight.w700),
            tabs: [
              Tab(text: 'Pending (${pending.length})'),
              Tab(text: 'Completed (${done.length})'),
            ],
          ),
        ),
        body: TabBarView(
          children: [_list(pending), _list(done)],
        ),
      ),
    );
  }

  Widget _list(List<HomeworkItem> items) {
    if (items.isEmpty) {
      return const Center(child: Text('Nothing here yet', style: TextStyle(color: AppColors.inkSoft)));
    }
    return ListView.separated(
      padding: const EdgeInsets.fromLTRB(20, 16, 20, 28),
      itemCount: items.length,
      separatorBuilder: (_, __) => const SizedBox(height: 12),
      itemBuilder: (_, i) {
        final h = items[i];
        return SoftCard(
          child: Row(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              Container(
                width: 4,
                height: 44,
                decoration: BoxDecoration(color: h.color, borderRadius: BorderRadius.circular(4)),
              ),
              const SizedBox(width: 14),
              Expanded(
                child: Column(
                  crossAxisAlignment: CrossAxisAlignment.start,
                  children: [
                    Row(
                      children: [
                        StatusPill(h.subject, h.color),
                        const Spacer(),
                        Text('Due ${_dm(h.due)}',
                            style: TextStyle(
                                color: h.done ? AppColors.green : AppColors.inkSoft,
                                fontSize: 12,
                                fontWeight: FontWeight.w600)),
                      ],
                    ),
                    const SizedBox(height: 10),
                    Text(h.title,
                        style: TextStyle(
                            fontWeight: FontWeight.w700,
                            fontSize: 14.5,
                            decoration: h.done ? TextDecoration.lineThrough : null,
                            color: h.done ? AppColors.inkSoft : AppColors.ink)),
                  ],
                ),
              ),
              const SizedBox(width: 8),
              Icon(h.done ? Icons.check_circle : Icons.radio_button_unchecked,
                  color: h.done ? AppColors.green : AppColors.line),
            ],
          ),
        );
      },
    );
  }

  static String _dm(DateTime d) {
    const m = ['Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun', 'Jul', 'Aug', 'Sep', 'Oct', 'Nov', 'Dec'];
    return '${d.day} ${m[d.month - 1]}';
  }
}
