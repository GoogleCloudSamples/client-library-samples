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

# [START dataproc_v1_jobcontroller_submit_job_as_operation]
import sys

import google.api_core.exceptions
from google.cloud import dataproc_v1


def submit_job_as_operation(project_id: str, region: str, cluster_name: str) -> None:
    """Submits a job as a long-running operation to a cluster.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        region: The Google Cloud region where the cluster is located (for example, 'us-central1').
        cluster_name: The name of an existing Dataproc cluster in the specified region.
    """
    client = dataproc_v1.JobControllerClient(
        client_options={"api_endpoint": f"{region}-dataproc.googleapis.com:443"}
    )

    job = dataproc_v1.Job(
        placement=dataproc_v1.JobPlacement(cluster_name=cluster_name),
        spark_sql_job=dataproc_v1.SparkSqlJob(
            query_list=dataproc_v1.QueryList(queries=["SELECT 1;"])
        ),
    )

    try:
        operation = client.submit_job_as_operation(
            project_id=project_id,
            region=region,
            job=job,
        )
        print(f"Submitted operation: {operation.operation.name}")
        response = operation.result()
        print(f"Job completed with ID: {response.reference.job_id}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to submit job to cluster {cluster_name} in {project_id}/{region}: {e}",
            file=sys.stderr,
        )
        raise
# [END dataproc_v1_jobcontroller_submit_job_as_operation]