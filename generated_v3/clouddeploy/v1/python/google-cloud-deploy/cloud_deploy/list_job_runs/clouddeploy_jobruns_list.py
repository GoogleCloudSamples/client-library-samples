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

# [START clouddeploy_v1_clouddeploy_jobruns_list]
import sys

import google.api_core.exceptions
from google.cloud import deploy_v1

client = deploy_v1.CloudDeployClient()


def list_job_runs(
    project_id: str,
    location_id: str,
    delivery_pipeline_id: str,
    release_id: str,
    rollout_id: str,
) -> None:
    """Use the list_job_runs method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region (for example, 'us-central1').
        delivery_pipeline_id: The ID of the Cloud Deploy delivery pipeline.
        release_id: The ID of the Cloud Deploy release.
        rollout_id: The ID of the Cloud Deploy rollout.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/"
        f"deliveryPipelines/{delivery_pipeline_id}/releases/{release_id}/"
        f"rollouts/{rollout_id}"
    )

    request = deploy_v1.ListJobRunsRequest(parent=parent)

    try:
        page_result = client.list_job_runs(request=request)
        for job_run in page_result:
            print(f"Job Run: {job_run.name}")
            print(f"Job ID: {job_run.job_id}")
            print(f"State: {job_run.state.name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: ListJobRuns request failed for rollout {rollout_id} in project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END clouddeploy_v1_clouddeploy_jobruns_list]