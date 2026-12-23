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

# [START gkehub_v1_gkehub_membershipbindings_list]
import sys

import google.api_core.exceptions
from google.cloud import gkehub_v1

client = gkehub_v1.GkeHubClient()


def list_membership_bindings(
    project_id: str, location_id: str, membership_id: str
) -> None:
    """List membership bindings for a fleet membership.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (region or 'global') where the membership is located.
        membership_id: The client-chosen ID of the Membership resource to list bindings for.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/memberships/{membership_id}"
    )

    request = gkehub_v1.ListMembershipBindingsRequest(parent=parent)

    try:
        response = client.list_membership_bindings(request=request)
        for binding in response:
            print(f"Membership binding: {binding.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the project, location, and membership ID exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListMembershipBindings failed for membership {membership_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )


# [END gkehub_v1_gkehub_membershipbindings_list]