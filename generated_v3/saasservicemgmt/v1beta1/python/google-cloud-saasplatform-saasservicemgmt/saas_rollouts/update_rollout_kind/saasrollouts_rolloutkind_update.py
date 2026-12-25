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

# [START saasservicemgmt_v1beta1_saasrollouts_rolloutkind_update]
import sys

import google.api_core.exceptions
from google.cloud import saasplatform_saasservicemgmt_v1beta1
from google.protobuf import field_mask_pb2


def update_rollout_kind(
    project_id: str, location_id: str, rollout_kind_id: str
) -> None:
    """Updates a RolloutKind resource with new labels.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID.
        rollout_kind_id: The identifier of the RolloutKind to update.
    """
    client = saasplatform_saasservicemgmt_v1beta1.SaasRolloutsClient()
    rollout_kind_name = (
        f"projects/{project_id}/locations/{location_id}/rolloutKinds/{rollout_kind_id}"
    )
    rollout_kind = saasplatform_saasservicemgmt_v1beta1.RolloutKind(
        name=rollout_kind_name,
        labels={"env": "staging"},
    )
    update_mask = field_mask_pb2.FieldMask(paths=["labels"])

    try:
        response = client.update_rollout_kind(
            rollout_kind=rollout_kind,
            update_mask=update_mask,
        )
        print(f"Updated RolloutKind: {response.name}")
        print(f"Create Time: {response.create_time}")
        print(f"Labels: {dict(response.labels)}")
        print(f"Unit Kind: {response.unit_kind}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update RolloutKind {rollout_kind_name} "
            f"(project_id={project_id}, location_id={location_id}, "
            f"rollout_kind_id={rollout_kind_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END saasservicemgmt_v1beta1_saasrollouts_rolloutkind_update]