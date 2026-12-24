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

# [START maintenance_v1_maintenance_summarize_maintenances]
import sys

import google.api_core.exceptions

try:
    from google.cloud import maintenance_api_v1 as maintenance_v1
except ImportError:
    from google.cloud import maintenance_v1  # type: ignore[no-redef]


def summarize_maintenances(location_id: str, project_id: str) -> None:
    """Summarizes maintenances in a project and location.

    Args:
        location_id: The Google Cloud location or region (for example,
          'us-central1' or '-' for all locations).
        project_id: The Google Cloud project ID to summarize maintenances for.
    """
    client = maintenance_v1.MaintenanceClient()
    parent = f"projects/{project_id}/locations/{location_id}"

    request = maintenance_v1.SummarizeMaintenancesRequest(
        parent=parent,
    )

    try:
        response = client.summarize_maintenances(request=request)
        print(f"Retrieved maintenance summary for {parent}:")
        for maintenance in response:
            print(
                f"Maintenance Name: {maintenance.maintenance_name}, "
                f"Title: {maintenance.title}, "
                f"Category: {maintenance.category.name}, "
                f"User Controllable: {maintenance.user_controllable}"
            )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to summarize maintenances for project_id={project_id}, "
            f"location_id={location_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END maintenance_v1_maintenance_summarize_maintenances]