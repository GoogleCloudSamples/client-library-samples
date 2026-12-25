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

# [START securesourcemanager_v1_securesourcemanager_instance_get]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1


def get_instance(project_id: str, location_id: str, instance_id: str) -> None:
    """Retrieves details of a Secure Source Manager instance.

    Args:
        project_id: The Google Cloud project ID where the instance is located.
        location_id: The Google Cloud region where the instance is deployed (for example, "us-central1").
        instance_id: The caller-assigned ID of the Secure Source Manager instance to retrieve.
    """
    client = securesourcemanager_v1.SecureSourceManagerClient(
        client_options={
            "api_endpoint": f"securesourcemanager.{location_id}.rep.googleapis.com"
        }
    )
    name = f"projects/{project_id}/locations/{location_id}/instances/{instance_id}"

    request = securesourcemanager_v1.GetInstanceRequest(
        name=name,
    )

    try:
        response = client.get_instance(request=request)
        print(f"Instance retrieved: {response.name}")
        print(f"Create time: {response.create_time}")
        if response.host_config:
            print(f"Host API: {response.host_config.api}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to retrieve instance {instance_id} in project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_instance_get]