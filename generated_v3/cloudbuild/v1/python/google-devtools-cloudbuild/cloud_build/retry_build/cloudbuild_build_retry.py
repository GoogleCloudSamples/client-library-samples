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

# [START cloudbuild_v1_cloudbuild_retry_build]
import sys

import google.api_core.exceptions
from google.cloud.devtools import cloudbuild_v1

client = cloudbuild_v1.CloudBuildClient()


def retry_build(project_id: str, build_id: str) -> None:
    """Use the retry_build method

    Args:
        project_id: The Google Cloud project ID.
        build_id: The server-generated ID of the build to retry.
    """
    request = cloudbuild_v1.RetryBuildRequest(
        project_id=project_id,
        id=build_id,
    )

    try:
        operation = client.retry_build(request=request)
        response = operation.result()

        print(f"Retried build ID: {response.id}")
        print(f"Status: {response.status.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: RetryBuild request failed for build {build_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END cloudbuild_v1_cloudbuild_retry_build]