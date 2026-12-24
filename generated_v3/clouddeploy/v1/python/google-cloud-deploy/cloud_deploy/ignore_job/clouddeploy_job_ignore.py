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

# [START clouddeploy_v1_clouddeploy_ignore_job]
import sys

import google.api_core.exceptions
from google.cloud import deploy_v1

client = deploy_v1.CloudDeployClient()


def ignore_job(
    project_id: str,
    location_id: str,
    delivery_pipeline_id: str,
    release_id: str,
    rollout_id: str,
    phase_id: str,
    job_id: str,
) -> None:
    """Use the ignore_job method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the delivery pipeline and rollout are located.
        delivery_pipeline_id: The caller-assigned ID of the DeliveryPipeline.
        release_id: The caller-assigned ID of the Release.
        rollout_id: The caller-assigned ID of the Rollout containing the job to ignore.
        phase_id: The ID of the phase within the Rollout that contains the job to ignore.
        job_id: The ID of the Job within the phase to ignore.
    """
    rollout = (
        f"projects/{project_id}/locations/{location_id}/"
        f"deliveryPipelines/{delivery_pipeline_id}/releases/{release_id}/"
        f"rollouts/{rollout_id}"
    )

    request = deploy_v1.IgnoreJobRequest(
        rollout=rollout,
        phase_id=phase_id,
        job_id=job_id,
    )

    try:
        response = client.ignore_job(request=request)
        print(f"Ignored job {job_id} in phase {phase_id} for rollout: {rollout}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.FailedPrecondition as e:
        print(
            f"Error: Verify that the job is in a state eligible to be ignored: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: IgnoreJob request failed for job {job_id} in phase {phase_id} "
            f"for rollout {rollout_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END clouddeploy_v1_clouddeploy_ignore_job]