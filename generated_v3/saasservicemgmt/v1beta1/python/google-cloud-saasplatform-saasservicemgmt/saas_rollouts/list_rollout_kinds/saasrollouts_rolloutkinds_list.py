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

# [START saasservicemgmt_v1beta1_saasrollouts_rolloutkinds_list]
import sys

import google.api_core.exceptions
from google.cloud import saasplatform_saasservicemgmt_v1beta1

client = saasplatform_saasservicemgmt_v1beta1.SaasRolloutsClient()


def list_rollout_kinds(project_id: str, location_id: str) -> None:
    """Lists rollout kinds in a given location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID.
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    try:
        request = saasplatform_saasservicemgmt_v1beta1.ListRolloutKindsRequest(
            parent=parent,
        )
        page_result = client.list_rollout_kinds(request=request)
        count = 0
        for rollout_kind in page_result:
            print(f"Rollout kind: {rollout_kind.name}")
            count += 1

        if count == 0:
            print(f"No rollout kinds found in {parent}.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the location exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListRolloutKinds request failed for location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END saasservicemgmt_v1beta1_saasrollouts_rolloutkinds_list]