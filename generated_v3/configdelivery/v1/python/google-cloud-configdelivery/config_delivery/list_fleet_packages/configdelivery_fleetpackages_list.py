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

# [START configdelivery_v1_configdelivery_fleetpackages_list]
import sys

import google.api_core.exceptions
from google.cloud import configdelivery_v1

client = configdelivery_v1.ConfigDeliveryClient(transport="rest")


def list_fleet_packages(project_id: str, location_id: str) -> None:
    """Lists fleet packages in a specified project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'us-central1').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = configdelivery_v1.ListFleetPackagesRequest(parent=parent)

    try:
        page_result = client.list_fleet_packages(request=request)
        for fleet_package in page_result:
            print(f"Fleet package name: {fleet_package.name}")
            print(f"Create time: {fleet_package.create_time}")
            print(f"State: {fleet_package.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list fleet packages in project '{project_id}' "
            f"location '{location_id}': {error}",
            file=sys.stderr,
        )
        raise
# [END configdelivery_v1_configdelivery_fleetpackages_list]