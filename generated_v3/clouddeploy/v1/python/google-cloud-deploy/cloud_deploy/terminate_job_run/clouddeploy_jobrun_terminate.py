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

# [START clouddeploy_v1_clouddeploy_terminate_job_run]
import sys

import google.api_core.exceptions
from google.cloud import deploy_v1

client = deploy_v1.CloudDeployClient()


def terminate_job_run(
    project_id: str,
    location_id: str,
    delivery_pipeline_id: str,
    release_id: str,
    rollout_id: str,
    job_run_id: str,
) -> None:
    """Use the terminate_job_run method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (region) of the Cloud Deploy resources, such as 'us-central1'.
        delivery_pipeline_id: The caller-chosen ID of the Delivery Pipeline.
        release_id: The caller-chosen ID of the Release.
        rollout_id: The caller-chosen ID of the Rollout.
        job_run_id: The server-generated UUID of the JobRun to terminate, captured from an active job run.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/deliveryPipelines/{delivery_pipeline_id}/releases/{release_id}"
        f"/rollouts/{rollout_id}/jobRuns/{job_run_id}"
    )

    try:
        response = client.terminate_job_run(name=name)
        print(f"Terminated job run: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.FailedPrecondition as e:
        print(
            f"Error: Verify that the job run is currently in progress: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: TerminateJobRun request failed for job run {job_run_id} in rollout {rollout_id}, release {release_id}, pipeline {delivery_pipeline_id}, location {location_id}, and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END clouddeploy_v1_clouddeploy_terminate_job_run]