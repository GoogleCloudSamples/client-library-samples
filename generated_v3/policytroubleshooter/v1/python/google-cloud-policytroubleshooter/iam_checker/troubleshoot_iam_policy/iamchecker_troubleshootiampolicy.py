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

# [START policytroubleshooter_v1_iamchecker_troubleshoot_iam_policy]
import sys

import google.api_core.exceptions
from google.cloud import policytroubleshooter_v1

client = policytroubleshooter_v1.IamCheckerClient()


def troubleshoot_iam_policy(project_id: str, principal: str) -> None:
    """Use the troubleshoot_iam_policy method.

    Args:
        project_id: The Google Cloud project ID of the resource to troubleshoot access for.
        principal: The email address of the principal (Google Account or service account) whose access is being evaluated.
    """
    access_tuple = policytroubleshooter_v1.AccessTuple(
        principal=principal,
        full_resource_name=f"//cloudresourcemanager.googleapis.com/projects/{project_id}",
        permission="resourcemanager.projects.get",
    )

    request = policytroubleshooter_v1.TroubleshootIamPolicyRequest(
        access_tuple=access_tuple
    )

    try:
        response = client.troubleshoot_iam_policy(request=request)
        print(f"Access evaluation result: {response.access.name}")
    except google.api_core.exceptions.PermissionDenied as e:
        print(
            f"Error: Ensure the caller has required permissions to troubleshoot policies: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.InvalidArgument as e:
        print(
            f"Error: Verify that the resource name, principal, and permission values are valid: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: TroubleshootIamPolicy request failed for project {project_id}: {e}",
            file=sys.stderr,
        )
# [END policytroubleshooter_v1_iamchecker_troubleshoot_iam_policy]