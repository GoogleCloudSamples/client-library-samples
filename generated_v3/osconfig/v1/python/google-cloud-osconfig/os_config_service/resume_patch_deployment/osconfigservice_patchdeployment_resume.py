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

# [START osconfig_v1_osconfigservice_resume_patch_deployment]
import sys

import google.api_core.exceptions
from google.cloud import osconfig_v1

client = osconfig_v1.OsConfigServiceClient()


def resume_patch_deployment(project_id: str, patch_deployment_id: str) -> None:
    """Use the resume_patch_deployment method

    Args:
        project_id: The Google Cloud project ID.
        patch_deployment_id: The ID of the patch deployment to resume.
    """
    name = f"projects/{project_id}/patchDeployments/{patch_deployment_id}"

    try:
        request = osconfig_v1.ResumePatchDeploymentRequest(name=name)
        response = client.resume_patch_deployment(request=request)
        print(f"Resumed patch deployment: {response.name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Verify that the patch deployment exists and that the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.FailedPrecondition as exc:
        print(
            f"Error: Verify that the patch deployment is currently paused before attempting to resume: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: ResumePatchDeployment failed for patch deployment {patch_deployment_id} in project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END osconfig_v1_osconfigservice_resume_patch_deployment]