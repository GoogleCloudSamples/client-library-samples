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

# [START maintenance_v1beta_maintenance_summarize_maintenances]
import sys

import google.api_core.exceptions
from google.cloud import maintenance_api_v1beta


def summarize_maintenances(location_id: str, project_id: str) -> None:
    """Summarizes maintenance events for a project and location.

    Args:
        location_id: Google Cloud region where the service is located (for
          example, 'us-central1').
        project_id: Google Cloud project ID or number.
    """
    client = maintenance_api_v1beta.MaintenanceClient()
    parent = f"projects/{project_id}/locations/{location_id}"

    request = maintenance_api_v1beta.SummarizeMaintenancesRequest(
        parent=parent,
    )

    try:
        page_result = client.summarize_maintenances(request=request)
        print(f"Retrieved maintenance summary for {parent}:")
        for summary in page_result:
            print(summary)
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to summarize maintenances for project_id={project_id}, location_id={location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END maintenance_v1beta_maintenance_summarize_maintenances]