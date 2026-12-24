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

# [START dataproc_v1_jobcontroller_submit_job]
import sys

import google.api_core.exceptions
from google.cloud import dataproc_v1


def submit_job(project_id: str, region: str, cluster_name: str) -> None:
    """Submits a Spark SQL job to a Dataproc cluster.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        region: The Google Cloud region where the service is located (for example, 'us-central1').
        cluster_name: The name of the Dataproc cluster to submit the job to.
    """
    api_endpoint = (
        "dataproc.googleapis.com"
        if region == "global"
        else f"{region}-dataproc.googleapis.com"
    )
    client = dataproc_v1.JobControllerClient(
        client_options={"api_endpoint": api_endpoint}
    )

    job = dataproc_v1.Job(
        placement=dataproc_v1.JobPlacement(cluster_name=cluster_name),
        spark_sql_job=dataproc_v1.SparkSqlJob(
            query_list=dataproc_v1.QueryList(queries=["SELECT 1;"])
        ),
    )

    try:
        response = client.submit_job(
            project_id=project_id,
            region=region,
            job=job,
        )
        print(f"Submitted job ID: {response.reference.job_id}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: submit_job failed for project_id={project_id}, region={region}, cluster_name={cluster_name}: {err}",
            file=sys.stderr,
        )
        raise
# [END dataproc_v1_jobcontroller_submit_job]