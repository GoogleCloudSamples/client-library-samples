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

# [START iam_v3beta_policybindings_policybindings_list]
import sys

import google.api_core.exceptions
from google.cloud import iam_v3beta


def list_policy_bindings(project_id: str, location_id: str) -> None:
    """Lists IAM policy bindings in a project and location.

    Args:
        project_id: The Google Cloud project identifier.
        location_id: The Google Cloud location identifier (for example, 'global').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    try:
        client = iam_v3beta.PolicyBindingsClient()
        request = iam_v3beta.ListPolicyBindingsRequest(parent=parent)
        response = client.list_policy_bindings(request=request)

        found = False
        for policy_binding in response:
            print(f"Policy binding name: {policy_binding.name}")
            found = True

        if not found:
            print(f"No policy bindings found in {parent}.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the parent resource exists and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListPolicyBindings request failed for parent {parent}: {e}",
            file=sys.stderr,
        )
# [END iam_v3beta_policybindings_policybindings_list]