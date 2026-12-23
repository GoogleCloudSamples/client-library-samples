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

# [START dataproc_v1_jobcontroller_job_update]
import sys

import google.api_core.exceptions
from google.cloud import dataproc_v1
from google.protobuf import field_mask_pb2


def update_job(job_id: str, project_id: str, region: str) -> None:
    """Updates an existing Dataproc job.

    Args:
        job_id: The ID of the Dataproc job to update.
        project_id: The Google Cloud project ID containing the target Dataproc job.
        region: The Dataproc region where the job was submitted (for example, 'us-central1').
    """
    # Dataproc requires regional endpoints for non-global requests.
    client = dataproc_v1.JobControllerClient(
        client_options={"api_endpoint": f"{region}-dataproc.googleapis.com:443"}
    )

    # JobController.UpdateJob supports updating only the 'labels' field.
    job = dataproc_v1.Job(
        labels={"environment": "production"}
    )
    update_mask = field_mask_pb2.FieldMask(paths=["labels"])
    request = dataproc_v1.UpdateJobRequest(
        project_id=project_id,
        region=region,
        job_id=job_id,
        job=job,
        update_mask=update_mask,
    )

    try:
        response = client.update_job(request=request)
        print(f"Job ID: {response.reference.job_id}")
        print(f"Labels: {dict(response.labels)}")
        print(f"Status: {response.status.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to update Dataproc job {job_id} in project {project_id}, region {region}: {err}",
            file=sys.stderr,
        )
        raise
# [END dataproc_v1_jobcontroller_job_update]