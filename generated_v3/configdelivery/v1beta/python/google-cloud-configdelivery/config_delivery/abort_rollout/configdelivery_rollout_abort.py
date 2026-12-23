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

# [START configdelivery_v1beta_configdelivery_abort_rollout]
import sys

import google.api_core.exceptions
from google.cloud import configdelivery_v1beta

client = configdelivery_v1beta.ConfigDeliveryClient(transport="rest")


def abort_rollout(
    project_id: str, location_id: str, fleet_package_id: str, rollout_id: str
) -> None:
    """Aborts an active rollout in Google Cloud Config Delivery.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region ID (for example, 'us-central1').
        fleet_package_id: The identifier of the FleetPackage containing the Rollout.
        rollout_id: The server-generated identifier of the Rollout to abort.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"fleetPackages/{fleet_package_id}/rollouts/{rollout_id}"
    )

    request = configdelivery_v1beta.AbortRolloutRequest(
        name=name,
    )

    try:
        operation = client.abort_rollout(request=request)
        response = operation.result()
        print(f"Rollout aborted: {response.name}")
        if response.create_time:
            print(f"Creation Date: {response.create_time}")
        if response.release:
            print(f"Release: {response.release}")
        if response.info:
            print(f"State: {response.info.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to abort rollout {rollout_id} in fleet package "
            f"{fleet_package_id} (project={project_id}, location={location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END configdelivery_v1beta_configdelivery_abort_rollout]