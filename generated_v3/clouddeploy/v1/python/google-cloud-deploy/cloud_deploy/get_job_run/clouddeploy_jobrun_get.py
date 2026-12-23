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

# [START clouddeploy_v1_clouddeploy_jobrun_get]
import sys

import google.api_core.exceptions
from google.cloud import deploy_v1

client = deploy_v1.CloudDeployClient()


def get_job_run(
    project_id: str,
    rollout_id: str,
    location_id: str,
    release_id: str,
    job_run_id: str,
    delivery_pipeline_id: str,
) -> None:
    """Use the get_job_run method

    Args:
        project_id: The Google Cloud project ID.
        rollout_id: The caller-chosen ID of the Cloud Deploy rollout.
        location_id: The Google Cloud region of the Cloud Deploy resources.
        release_id: The caller-chosen ID of the Cloud Deploy release.
        job_run_id: The server-generated ID of the Cloud Deploy job run.
        delivery_pipeline_id: The caller-chosen ID of the Cloud Deploy delivery pipeline.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/deliveryPipelines/"
        f"{delivery_pipeline_id}/releases/{release_id}/rollouts/{rollout_id}/"
        f"jobRuns/{job_run_id}"
    )

    try:
        response = client.get_job_run(name=name)
        print(f"Retrieved job run: {response.name}")
        print(f"Job run state: {response.state}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetJobRun request failed for job run {job_run_id} in "
            f"project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END clouddeploy_v1_clouddeploy_jobrun_get]