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

# [START configdelivery_v1alpha_configdelivery_release_update]
import sys

import google.api_core.exceptions
from google.cloud import configdelivery_v1alpha
from google.protobuf import field_mask_pb2

client = configdelivery_v1alpha.ConfigDeliveryClient(transport="rest")


def update_release(
    project_id: str,
    location_id: str,
    resource_bundle_id: str,
    release_id: str,
) -> None:
    """Update the labels of an existing draft Config Delivery release.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region/location ID.
        resource_bundle_id: The ID of the parent ResourceBundle.
        release_id: The ID of the Release to update.
    """
    update_mask = field_mask_pb2.FieldMask(paths=["labels"])
    release = configdelivery_v1alpha.Release(
        name=(
            f"projects/{project_id}/locations/{location_id}/"
            f"resourceBundles/{resource_bundle_id}/releases/{release_id}"
        ),
        labels={
            "environment": "staging",
            "configdelivery-skip-creating-variant-resources": "false",
        },
        lifecycle=configdelivery_v1alpha.Release.Lifecycle.DRAFT,
        version="v1.0.0",
    )

    try:
        operation = client.update_release(
            release=release,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Release Name: {response.name}")
        print(f"Create Time: {response.create_time}")
        print(f"Labels: {dict(response.labels)}")
        print(
            "Lifecycle: "
            f"{configdelivery_v1alpha.Release.Lifecycle(response.lifecycle).name}"
        )
        print(f"Version: {response.version}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update release {release_id} in resource bundle "
            f"{resource_bundle_id} (project={project_id}, location={location_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END configdelivery_v1alpha_configdelivery_release_update]