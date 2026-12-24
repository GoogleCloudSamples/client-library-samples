# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START databasecenter_v1beta_databasecenter_aggregate_issue_stats]
import sys

import google.api_core.exceptions
from google.cloud import databasecenter_v1beta


def aggregate_issue_stats(project_id: str) -> None:
    """Aggregates database issue statistics for a Google Cloud project.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
    """
    client = databasecenter_v1beta.DatabaseCenterClient()

    parent = f"projects/{project_id}"

    request = databasecenter_v1beta.AggregateIssueStatsRequest(
        parent=parent,
    )

    try:
        response = client.aggregate_issue_stats(request=request)
        print(f"Aggregated issue statistics retrieved for: {parent}")
        print(
            f"Total resource groups count: "
            f"{response.total_resource_groups_count}"
        )
        print(f"Total resources count: {response.total_resources_count}")
        for group_stat in response.issue_group_stats:
            print(
                f"Issue group: {group_stat.display_name}, "
                f"resources_count: {group_stat.resources_count}"
            )
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to aggregate issue stats for "
            f"project_id={project_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END databasecenter_v1beta_databasecenter_aggregate_issue_stats]