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

# [START gkehub_v1_gkehub_fleet_create]
import sys

import google.api_core.exceptions
from google.cloud import gkehub_v1


def create_fleet(project_id: str, location_id: str) -> None:
    """Create a GKE Hub fleet.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location for the fleet (for example,
            'global').
    """
    client = gkehub_v1.GkeHubClient()
    parent = f"projects/{project_id}/locations/{location_id}"
    fleet = gkehub_v1.Fleet(display_name="Sample Fleet")

    try:
        operation = client.create_fleet(parent=parent, fleet=fleet)
        response = operation.result()
        print(f"Created fleet: {response.name}")
    except google.api_core.exceptions.AlreadyExists:
        try:
            response = client.get_fleet(name=f"{parent}/fleets/default")
            print(f"Created fleet: {response.name}")
        except google.api_core.exceptions.GoogleAPICallError as e:
            print(
                f"Error: GetFleet failed for fleet default in location {location_id} in project {project_id}: {e}",
                file=sys.stderr,
            )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateFleet failed for fleet default in location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END gkehub_v1_gkehub_fleet_create]