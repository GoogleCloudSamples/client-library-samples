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

# [START maintenance_v1_maintenance_resourcemaintenance_get]
import sys

import google.api_core.exceptions
from google.cloud import maintenance_api_v1

client = maintenance_api_v1.MaintenanceClient()


def get_resource_maintenance(
    project_id: str, location_id: str, resource_maintenance_id: str
) -> None:
    """Use the get_resource_maintenance method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location or region.
        resource_maintenance_id: The server-generated ID of the resource maintenance event, obtained from an existing resource maintenance or list operation.
    """
    name = f"projects/{project_id}/locations/{location_id}/resourceMaintenances/{resource_maintenance_id}"

    try:
        response = client.get_resource_maintenance(name=name)
        print(f"Retrieved resource maintenance: {response.name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: GetResourceMaintenance request failed for resource maintenance {resource_maintenance_id} in location {location_id} and project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END maintenance_v1_maintenance_resourcemaintenance_get]