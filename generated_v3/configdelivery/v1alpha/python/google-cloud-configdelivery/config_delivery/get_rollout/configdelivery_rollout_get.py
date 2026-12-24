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

# [START configdelivery_v1alpha_configdelivery_rollout_get]
import sys

import google.api_core.exceptions
from google.cloud import configdelivery_v1alpha

client = configdelivery_v1alpha.ConfigDeliveryClient(transport="rest")


def get_rollout(project_id: str, location_id: str, fleet_package_id: str, rollout_id: str) -> None:
    """Retrieves a rollout resource.

    Args:
        project_id: The Google Cloud project ID hosting the FleetPackage and Rollout.
        location_id: The Google Cloud location where the FleetPackage resides.
        fleet_package_id: The ID of an existing FleetPackage.
        rollout_id: The server-generated ID of the rollout to retrieve.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"fleetPackages/{fleet_package_id}/rollouts/{rollout_id}"
    )

    request = configdelivery_v1alpha.GetRolloutRequest(
        name=name,
    )

    try:
        response = client.get_rollout(request=request)
        print(f"Rollout Name: {response.name}")
        print(f"Create Time: {response.create_time}")
        print(f"Release: {response.release}")
        if response.info:
            print(f"State: {response.info.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get rollout '{rollout_id}' in project '{project_id}', "
            f"location '{location_id}', fleet_package '{fleet_package_id}': {e}",
            file=sys.stderr,
        )
        raise
# [END configdelivery_v1alpha_configdelivery_rollout_get]