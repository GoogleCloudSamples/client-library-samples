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

# [START configdelivery_v1_configdelivery_resourcebundle_get]
import sys

import google.api_core.exceptions
from google.cloud import configdelivery_v1

client = configdelivery_v1.ConfigDeliveryClient(transport="rest")


def get_resource_bundle(
    project_id: str, location_id: str, resource_bundle_id: str
) -> None:
    """Retrieves an existing ResourceBundle.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID.
        resource_bundle_id: The identifier of the ResourceBundle to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/resourceBundles/{resource_bundle_id}"

    request = configdelivery_v1.GetResourceBundleRequest(
        name=name,
    )

    try:
        response = client.get_resource_bundle(request=request)
        print(f"Retrieved resource bundle: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Update time: {response.update_time}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to retrieve resource bundle {resource_bundle_id} "
            f"in project {project_id}, location {location_id}: {err}",
            file=sys.stderr,
        )
        raise


# [END configdelivery_v1_configdelivery_resourcebundle_get]