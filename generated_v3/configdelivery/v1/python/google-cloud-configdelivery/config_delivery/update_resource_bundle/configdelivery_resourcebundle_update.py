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

# [START configdelivery_v1_configdelivery_resourcebundle_update]
import sys

import google.api_core.exceptions
from google.cloud import configdelivery_v1
from google.protobuf import field_mask_pb2

client = configdelivery_v1.ConfigDeliveryClient(transport="rest")


def update_resource_bundle(
    project_id: str, location_id: str, resource_bundle_id: str
) -> None:
    """Updates a ResourceBundle resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID.
        resource_bundle_id: The ID of the ResourceBundle to update. Must start
          with a lowercase letter and contain only lowercase letters, digits,
          and hyphens (up to 63 characters).
    """
    resource_bundle = configdelivery_v1.ResourceBundle(
        name=f"projects/{project_id}/locations/{location_id}/resourceBundles/{resource_bundle_id}",
        description="Updated description for the resource bundle",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_resource_bundle(
            resource_bundle=resource_bundle,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated resource bundle: {response.name}")
        print(f"Create Time: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"Update Time: {response.update_time}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update resource bundle '{resource_bundle_id}' "
            f"in project '{project_id}' and location '{location_id}': {e}",
            file=sys.stderr,
        )
        raise
# [END configdelivery_v1_configdelivery_resourcebundle_update]