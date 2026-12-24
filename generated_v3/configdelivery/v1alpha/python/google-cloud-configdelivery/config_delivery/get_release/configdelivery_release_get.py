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

# [START configdelivery_v1alpha_configdelivery_release_get]
import sys

import google.api_core.exceptions
from google.cloud import configdelivery_v1alpha

client = configdelivery_v1alpha.ConfigDeliveryClient(transport="rest")


def get_release(
    project_id: str, location_id: str, resource_bundle_id: str, release_id: str
) -> None:
    """Retrieves a Release resource from Config Delivery.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region (for example, 'us-central1') where
          the ResourceBundle is located.
        resource_bundle_id: The caller-specified ID of the parent ResourceBundle.
        release_id: The caller-specified ID of the Release to retrieve.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"resourceBundles/{resource_bundle_id}/releases/{release_id}"
    )

    request = configdelivery_v1alpha.GetReleaseRequest(name=name)

    try:
        response = client.get_release(request=request)
        print(f"Retrieved release: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Lifecycle: {response.lifecycle.name}")
        print(f"Version: {response.version}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get release project_id={project_id} "
            f"location_id={location_id} resource_bundle_id={resource_bundle_id} "
            f"release_id={release_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END configdelivery_v1alpha_configdelivery_release_get]