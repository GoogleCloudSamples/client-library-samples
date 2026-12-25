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

# [START dataflow_v1beta3_jobsv1beta3_job_get]
import sys

import google.api_core.exceptions
from google.cloud import dataflow_v1beta3

client = dataflow_v1beta3.JobsV1Beta3Client()


def get_job(project_id: str, location_id: str, job_id: str) -> None:
    """Retrieves the state and metadata of an existing Cloud Dataflow job.

    Args:
        project_id: The Google Cloud project ID that the Dataflow job belongs to.
        location_id: The Google Cloud region where the Dataflow job is located, such as us-central1.
        job_id: The server-generated ID of the Dataflow job. Obtain this from a job creation response or by listing jobs in the project and region.
    """
    try:
        request = dataflow_v1beta3.GetJobRequest(
            project_id=project_id,
            location=location_id,
            job_id=job_id,
        )
        response = client.get_job(request=request)

        print(f"Job ID: {response.id}")
        print(f"Job Name: {response.name}")
        print(f"Job State: {response.current_state}")
    except google.api_core.exceptions.NotFound as err:
        print(
            f"Error: Verify that the job exists and the identifiers are correct: {err}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"Error: GetJob request failed for job {job_id} at location {location_id} in project {project_id}: {err}",
            file=sys.stderr,
        )
# [END dataflow_v1beta3_jobsv1beta3_job_get]