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

# [START saasservicemgmt_v1beta1_saasrollouts_rollout_create]
import sys

import google.api_core.exceptions
from google.cloud import saasplatform_saasservicemgmt_v1beta1

client = saasplatform_saasservicemgmt_v1beta1.SaasRolloutsClient()


def create_rollout(
    rollout_id: str,
    project_id: str,
    location_id: str,
    rollout_kind_id: str,
    release_id: str,
) -> None:
    """Creates a new rollout resource.

    Args:
        rollout_id: The client-assigned ID for the new rollout.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location for the resource.
        rollout_kind_id: The ID of the existing RolloutKind defining the rollout policy.
        release_id: The ID of the existing Release to roll out.
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    rollout = saasplatform_saasservicemgmt_v1beta1.Rollout(
        rollout_kind=f"projects/{project_id}/locations/{location_id}/rolloutKinds/{rollout_kind_id}",
        release=f"projects/{project_id}/locations/{location_id}/releases/{release_id}",
    )

    try:
        response = client.create_rollout(
            parent=parent,
            rollout=rollout,
            rollout_id=rollout_id,
        )
        print(f"Created rollout: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create rollout {rollout_id!r} in project {project_id!r}, "
            f"location {location_id!r} with rollout_kind {rollout_kind_id!r}: {error}",
            file=sys.stderr,
        )
        raise
# [END saasservicemgmt_v1beta1_saasrollouts_rollout_create]