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

# [START run_v2_instances_instance_create]
import sys

import google.api_core.exceptions
from google.cloud import run_v2


def create_instance(instance_id: str, project_id: str, location_id: str) -> None:
    """Creates a Cloud Run instance.

    Args:
        instance_id: The unique identifier for the instance. Must begin with a
            letter, cannot end with a hyphen, and must contain fewer than 50
            characters.
        project_id: The Google Cloud project ID.
        location_id: The Cloud Run region (for example, 'us-central1').
    """
    client = run_v2.InstancesClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    instance = run_v2.Instance(
        containers=[
            run_v2.Container(
                image="us-docker.pkg.dev/cloudrun/container/hello",
            ),
        ],
    )

    request = run_v2.CreateInstanceRequest(
        parent=parent,
        instance=instance,
        instance_id=instance_id,
    )

    try:
        operation = client.create_instance(request=request)
        response = operation.result()
        print(f"Created instance: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create instance {instance_id} in {parent}: {e}",
            file=sys.stderr,
        )
        raise
# [END run_v2_instances_instance_create]