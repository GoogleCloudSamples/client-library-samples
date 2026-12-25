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

# [START configdelivery_v1beta_configdelivery_resourcebundles_list]
import sys

import google.api_core.exceptions
from google.cloud import configdelivery_v1beta

client = configdelivery_v1beta.ConfigDeliveryClient(transport="rest")


def list_resource_bundles(project_id: str, location_id: str) -> None:
    """Lists resource bundles in a specified location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID.
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = configdelivery_v1beta.ListResourceBundlesRequest(
        parent=parent,
    )

    try:
        response = client.list_resource_bundles(request=request)
        for resource_bundle in response:
            print(f"Resource bundle name: {resource_bundle.name}")
            if resource_bundle.create_time:
                print(f"Creation date: {resource_bundle.create_time}")
            if resource_bundle.description:
                print(f"Description: {resource_bundle.description}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list resource bundles for project '{project_id}' "
            f"in location '{location_id}': {error}",
            file=sys.stderr,
        )
        raise
# [END configdelivery_v1beta_configdelivery_resourcebundles_list]