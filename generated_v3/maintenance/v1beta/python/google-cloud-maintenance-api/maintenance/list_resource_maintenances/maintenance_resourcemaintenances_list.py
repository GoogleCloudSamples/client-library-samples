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

# [START maintenance_list_resource_maintenances]
import sys

import google.api_core.exceptions
from google.cloud import maintenance_api_v1beta


def list_resource_maintenances(project_id: str, location_id: str) -> None:
    """Lists resource maintenance events in a given project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location or region (for example,
          'us-central1' or '-' for all locations).
    """
    client = maintenance_api_v1beta.MaintenanceClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    request = maintenance_api_v1beta.ListResourceMaintenancesRequest(
        parent=parent
    )

    try:
        page_result = client.list_resource_maintenances(request=request)
        count = 0
        for resource_maintenance in page_result:
            count += 1
            print(f"Resource maintenance: {resource_maintenance.name}")
        print(f"Listed {count} resource maintenances in {parent}.")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list resource maintenances for project_id={project_id} location_id={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END maintenance_list_resource_maintenances]