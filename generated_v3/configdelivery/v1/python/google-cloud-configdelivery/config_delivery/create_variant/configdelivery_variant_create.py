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

# [START configdelivery_v1_configdelivery_variant_create]
import sys

import google.api_core.exceptions
from google.cloud import configdelivery_v1

client = configdelivery_v1.ConfigDeliveryClient(transport="rest")


def create_variant(
    variant_id: str,
    project_id: str,
    location_id: str,
    resource_bundle_id: str,
    release_id: str,
) -> None:
    """Creates a variant within a specified release.

    Args:
        variant_id: The caller-specified identifier for the Variant.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region.
        resource_bundle_id: The ID of the parent ResourceBundle.
        release_id: The ID of the parent Release.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/"
        f"resourceBundles/{resource_bundle_id}/releases/{release_id}"
    )

    manifest_yaml = (
        "apiVersion: v1\n"
        "kind: ConfigMap\n"
        "metadata:\n"
        "  name: example-config\n"
        "data:\n"
        "  tier: frontend\n"
    )

    variant = configdelivery_v1.Variant(
        resources=[manifest_yaml],
    )

    try:
        operation = client.create_variant(
            parent=parent,
            variant_id=variant_id,
            variant=variant,
        )
        response = operation.result()
        print(f"Created variant: {response.name}")
        print(f"Create time: {response.create_time}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create variant {variant_id!r} in release "
            f"{release_id!r} of resource bundle {resource_bundle_id!r} "
            f"(project={project_id!r}, location={location_id!r}): {e}",
            file=sys.stderr,
        )
        raise


# [END configdelivery_v1_configdelivery_variant_create]