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

# [START configdelivery_v1_configdelivery_releases_list]
import sys

import google.api_core.exceptions
from google.cloud import configdelivery_v1

client = configdelivery_v1.ConfigDeliveryClient(transport="rest")


def list_releases(project_id: str, location_id: str, resource_bundle_id: str) -> None:
    """Lists the releases belonging to a resource bundle.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location for the resource bundle.
        resource_bundle_id: The ID of the parent ResourceBundle.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/"
        f"resourceBundles/{resource_bundle_id}"
    )

    request = configdelivery_v1.ListReleasesRequest(
        parent=parent,
    )

    try:
        page_result = client.list_releases(request=request)
        for release in page_result:
            print(f"Release name: {release.name}")
            print(f"Create time: {release.create_time}")
            print(f"Lifecycle: {release.lifecycle.name}")
            print(f"Version: {release.version}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list releases for project_id={project_id}, "
            f"location_id={location_id}, resource_bundle_id={resource_bundle_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END configdelivery_v1_configdelivery_releases_list]