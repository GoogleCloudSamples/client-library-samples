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

# [START cloudbuild_v1_cloudbuild_run_build_trigger]
import sys

import google.api_core.exceptions
from google.cloud.devtools import cloudbuild_v1

client = cloudbuild_v1.CloudBuildClient()


def run_build_trigger(project_id: str, trigger_id: str) -> None:
    """Execute a Cloud Build trigger and wait for the operation to complete.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        trigger_id: Identifier (id or name) of the BuildTrigger (for example, 'example-trigger-id').
    """
    source = cloudbuild_v1.RepoSource(
        project_id=project_id,
        repo_name="example-repo",
        branch_name="main",
    )

    request = cloudbuild_v1.RunBuildTriggerRequest(
        project_id=project_id,
        trigger_id=trigger_id,
        source=source,
    )

    try:
        operation = client.run_build_trigger(request=request)
        build = operation.result()

        print(f"Build ID: {build.id}")
        print(f"Build status: {build.status.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to run build trigger {trigger_id} in project {project_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END cloudbuild_v1_cloudbuild_run_build_trigger]