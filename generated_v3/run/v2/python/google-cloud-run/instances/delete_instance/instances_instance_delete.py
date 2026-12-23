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

# [START run_v2_instances_instance_delete]
import sys

from google.api_core import exceptions
from google.cloud import run_v2


def delete_instance(project_id: str, location_id: str, instance_id: str) -> None:
    """Deletes an instance in Cloud Run.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region of the instance.
        instance_id: The identifier of the Cloud Run instance.
    """
    client = run_v2.InstancesClient()
    name = f"projects/{project_id}/locations/{location_id}/instances/{instance_id}"

    try:
        # DeleteInstance is a long-running operation; wait for it to complete.
        operation = client.delete_instance(name=name)
        operation.result()
        print(f"Deleted instance: {name}")
    except exceptions.NotFound as e:
        print(
            f"error: instance not found (project_id={project_id}, location_id={location_id}, instance_id={instance_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END run_v2_instances_instance_delete]