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

# [START configdelivery_v1alpha_configdelivery_abort_rollout]
import sys

import google.api_core.exceptions
from google.cloud import configdelivery_v1alpha

client = configdelivery_v1alpha.ConfigDeliveryClient(transport="rest")


def abort_rollout(
    project_id: str,
    location_id: str,
    fleet_package_id: str,
    rollout_id: str,
) -> None:
    """Aborts an active Config Delivery rollout.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region/location ID (for example, 'us-central1').
        fleet_package_id: The caller-specified identifier of the FleetPackage.
        rollout_id: The server-generated identifier of the Rollout to abort.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/fleetPackages/{fleet_package_id}/rollouts/{rollout_id}"
    )

    request = configdelivery_v1alpha.AbortRolloutRequest(name=name)

    try:
        operation = client.abort_rollout(request=request)
        response = operation.result()
        print(f"Aborted rollout: {response.name}")
        if response.create_time:
            print(f"Creation Date: {response.create_time}")
        if response.release:
            print(f"Release: {response.release}")
        if response.info:
            print(f"State: {response.info.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to abort rollout {rollout_id} for fleet package "
            f"{fleet_package_id} in {project_id}/{location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END configdelivery_v1alpha_configdelivery_abort_rollout]