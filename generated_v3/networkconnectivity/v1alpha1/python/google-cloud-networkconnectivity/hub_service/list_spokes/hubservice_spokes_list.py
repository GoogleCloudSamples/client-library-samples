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

# [START networkconnectivity_v1alpha1_hubservice_spokes_list]
import sys

import google.api_core.exceptions
from google.cloud import networkconnectivity_v1alpha1

client = networkconnectivity_v1alpha1.HubServiceClient()


def list_spokes(project_id: str, location_id: str) -> None:
    """Lists spokes in a given project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location ID (for example, 'us-central1' or '-' for
          all locations).
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    try:
        response = client.list_spokes(parent=parent)
        for spoke in response:
            print(f"Spoke name: {spoke.name}")
            print(f"Associated hub: {spoke.hub}")
            print(f"Creation date: {spoke.create_time}")
            print(f"Spoke state: {spoke.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list spokes in project '{project_id}' and location '{location_id}': {error}",
            file=sys.stderr,
        )
        raise
# [END networkconnectivity_v1alpha1_hubservice_spokes_list]