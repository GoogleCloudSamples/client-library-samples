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

# [START memorystore_v1beta_memorystore_instance_update]
import sys

import google.api_core.exceptions
from google.cloud import memorystore_v1beta
from google.protobuf import field_mask_pb2

client = memorystore_v1beta.MemorystoreClient()


def update_instance(project_id: str, location_id: str, instance_id: str) -> None:
    """Updates an existing Memorystore instance.

    Args:
        project_id: The ID of the Google Cloud project.
        location_id: The Google Cloud region where the instance is located.
        instance_id: The ID of the existing Memorystore instance to update.
    """
    instance_name = (
        f"projects/{project_id}/locations/{location_id}/instances/{instance_id}"
    )

    instance = memorystore_v1beta.Instance(
        name=instance_name,
        labels={"env": "test"},
    )
    update_mask = field_mask_pb2.FieldMask(paths=["labels"])

    try:
        operation = client.update_instance(
            instance=instance,
            update_mask=update_mask,
        )
        print("Waiting for operation to complete...")
        response = operation.result()
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Labels: {dict(response.labels)}")
        print(f"State: {response.state.name}")
        print(f"UID: {response.uid}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update instance {instance_id} in "
            f"projects/{project_id}/locations/{location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END memorystore_v1beta_memorystore_instance_update]