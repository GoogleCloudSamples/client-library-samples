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

# [START clouderrorreporting_v1beta1_errorstatsservice_groupstats_list]
import sys

import google.api_core.exceptions
from google.cloud import errorreporting_v1beta1

client = errorreporting_v1beta1.ErrorStatsServiceClient()


def list_group_stats(project_id: str) -> None:
    """Lists error group statistics for the specified project.

    Args:
        project_id: The Google Cloud project ID.
    """
    project_name = f"projects/{project_id}"
    time_range = errorreporting_v1beta1.QueryTimeRange(
        period=errorreporting_v1beta1.QueryTimeRange.Period.PERIOD_30_DAYS
    )

    request = errorreporting_v1beta1.ListGroupStatsRequest(
        project_name=project_name,
        time_range=time_range,
    )

    try:
        response = client.list_group_stats(request=request)
        for error_group_stat in response:
            print(
                f"Group ID: {error_group_stat.group.group_id}, "
                f"Count: {error_group_stat.count}"
            )
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: ListGroupStats request failed for project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END clouderrorreporting_v1beta1_errorstatsservice_groupstats_list]