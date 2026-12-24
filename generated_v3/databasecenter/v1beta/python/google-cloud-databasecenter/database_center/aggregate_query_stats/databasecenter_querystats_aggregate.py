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

# [START databasecenter_v1beta_databasecenter_aggregate_query_stats]
import sys

import google.api_core.exceptions
from google.cloud import databasecenter_v1beta

client = databasecenter_v1beta.DatabaseCenterClient()


def aggregate_query_stats(project_id: str) -> None:
    """Aggregates query statistics for database resources in a project.

    Args:
        project_id: The Google Cloud project ID.
    """
    parent = f"projects/{project_id}"

    request = databasecenter_v1beta.AggregateQueryStatsRequest(
        parent=parent,
    )

    try:
        response = client.aggregate_query_stats(request=request)
        print(f"Aggregated query stats retrieved for {parent}:")
        for query_stat in response.query_stats:
            print(query_stat)
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the project exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: AggregateQueryStats request failed for project {project_id}: {e}",
            file=sys.stderr,
        )
# [END databasecenter_v1beta_databasecenter_aggregate_query_stats]