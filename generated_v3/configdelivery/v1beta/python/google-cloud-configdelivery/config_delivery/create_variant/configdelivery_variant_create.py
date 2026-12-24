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

# [START configdelivery_v1beta_configdelivery_variant_create]
import sys

import google.api_core.exceptions
from google.cloud import configdelivery_v1beta

client = configdelivery_v1beta.ConfigDeliveryClient(transport="rest")


def create_variant(
    variant_id: str,
    project_id: str,
    location_id: str,
    resource_bundle_id: str,
    release_id: str,
) -> None:
    """Creates a Variant in a Release.

    Args:
        variant_id: The ID to use for the Variant, which becomes the final
          component of the Variant's resource name.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'us-central1').
        resource_bundle_id: The ID of the parent ResourceBundle.
        release_id: The ID of the parent Release.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}"
        f"/resourceBundles/{resource_bundle_id}/releases/{release_id}"
    )
    variant = configdelivery_v1beta.Variant(
        resources=[
            "apiVersion: v1\nkind: ConfigMap\nmetadata:\n  name: example-config\ndata:\n  key: value\n"
        ]
    )

    try:
        operation = client.create_variant(
            parent=parent,
            variant_id=variant_id,
            variant=variant,
        )
        response = operation.result()
        print(f"Create time: {response.create_time}")
        print(f"Created variant: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to create variant {variant_id} in release "
            f"{release_id} (project={project_id}, location={location_id}): {err}",
            file=sys.stderr,
        )
        raise
# [END configdelivery_v1beta_configdelivery_variant_create]