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

# [START clouddeploy_v1_clouddeploy_retry_job]
import sys

import google.api_core.exceptions
from google.cloud import deploy_v1

client = deploy_v1.CloudDeployClient()


def retry_job(
    project_id: str,
    location_id: str,
    delivery_pipeline_id: str,
    release_id: str,
    rollout_id: str,
    phase_id: str,
    job_id: str,
) -> None:
    """Use the retry_job method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the delivery pipeline and rollout are located (such as 'us-central1').
        delivery_pipeline_id: The ID of the delivery pipeline.
        release_id: The ID of the release.
        rollout_id: The ID of the rollout containing the job to retry.
        phase_id: The phase ID within the rollout that the job belongs to.
        job_id: The ID of the job in the specified phase to retry.
    """
    rollout = (
        f"projects/{project_id}/locations/{location_id}/"
        f"deliveryPipelines/{delivery_pipeline_id}/releases/{release_id}/"
        f"rollouts/{rollout_id}"
    )

    request = deploy_v1.RetryJobRequest(
        rollout=rollout,
        phase_id=phase_id,
        job_id=job_id,
    )

    try:
        response = client.retry_job(request=request)
        print(f"Retried job {job_id} in phase {phase_id} for rollout {rollout_id}.")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.FailedPrecondition as exc:
        print(
            f"Error: Ensure the rollout and job are in an eligible state for retry: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: RetryJob request failed for job {job_id} in rollout {rollout_id} in location {location_id} and project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END clouddeploy_v1_clouddeploy_retry_job]