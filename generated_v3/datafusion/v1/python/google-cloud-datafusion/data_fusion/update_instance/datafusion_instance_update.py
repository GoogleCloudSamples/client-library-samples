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

# [START datafusion_v1_datafusion_instance_update]
import sys

import google.api_core.exceptions
from google.cloud import data_fusion_v1

client = data_fusion_v1.DataFusionClient()


def update_instance(project_id: str, location_id: str, instance_id: str) -> None:
    """Updates labels on an existing Cloud Data Fusion instance.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region (for example, "us-central1").
        instance_id: The ID of the existing Data Fusion instance to update.
    """
    instance = data_fusion_v1.Instance(
        name=f"projects/{project_id}/locations/{location_id}/instances/{instance_id}",
        labels={"env": "production"},
    )

    try:
        operation = client.update_instance(
            instance=instance,
        )
        print("Waiting for instance update operation to complete...")
        response = operation.result()
        print(f"Updated instance: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Instance state: {response.state.name}")
        print(f"Labels: {dict(response.labels)}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to update Data Fusion instance {instance_id} in "
            f"project {project_id}, location {location_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END datafusion_v1_datafusion_instance_update]