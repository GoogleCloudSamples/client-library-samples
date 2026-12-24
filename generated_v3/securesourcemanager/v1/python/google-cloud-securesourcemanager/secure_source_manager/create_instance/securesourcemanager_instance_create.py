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

# [START securesourcemanager_v1_securesourcemanager_instance_create]
import sys

import google.api_core.exceptions
from google.cloud import securesourcemanager_v1


def create_instance(instance_id: str, project_id: str, location_id: str) -> None:
    """Create a Secure Source Manager instance.

    Args:
        instance_id: A unique, caller-chosen identifier for the instance. Valid values contain lowercase letters, numbers, and hyphens.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the instance is deployed (for example, 'us-central1').
    """
    client = securesourcemanager_v1.SecureSourceManagerClient(
        client_options={
            "api_endpoint": f"securesourcemanager.{location_id}.rep.googleapis.com"
        }
    )
    parent = f"projects/{project_id}/locations/{location_id}"
    instance = securesourcemanager_v1.Instance(
        labels={"environment": "example-environment"}
    )

    try:
        operation = client.create_instance(
            parent=parent,
            instance_id=instance_id,
            instance=instance,
        )
        print("Waiting for instance creation to complete...")
        response = operation.result(timeout=None)
        print(f"Created instance: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create instance {instance_id} in project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END securesourcemanager_v1_securesourcemanager_instance_create]