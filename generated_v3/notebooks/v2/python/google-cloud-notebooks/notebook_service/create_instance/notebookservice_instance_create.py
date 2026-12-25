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

# [START notebooks_v2_notebookservice_instance_create]
import sys

from google.api_core import exceptions
from google.cloud import notebooks_v2


def create_instance(project_id: str, location_id: str, instance_id: str) -> None:
    """Creates a Notebooks instance.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location or region where the instance is
          created, such as us-central1.
        instance_id: The caller-chosen unique identifier for the instance. Must
          start with a lowercase letter followed by lowercase letters, numbers,
          or hyphens.
    """
    # Notebooks instances require a zonal location. Append a default zone if a region is provided.
    if location_id.count("-") == 1:
        location_id = f"{location_id}-a"

    client = notebooks_v2.NotebookServiceClient()
    parent = f"projects/{project_id}/locations/{location_id}"
    instance = notebooks_v2.Instance(
        gce_setup=notebooks_v2.GceSetup(
            machine_type="e2-standard-4",
            disable_public_ip=True,
            metadata={
                "notebook-disable-downloads": "true",
            },
        )
    )

    try:
        operation = client.create_instance(
            parent=parent,
            instance_id=instance_id,
            instance=instance,
        )
        response = operation.result()
        print(f"Created instance: {response.name}")
    except exceptions.AlreadyExists as exc:
        print(
            "Error: Verify the instance ID is unique within the project and location: "
            f"{exc}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as exc:
        print(
            f"Error: CreateInstance failed for instance {instance_id} in "
            f"location {location_id} of project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END notebooks_v2_notebookservice_instance_create]