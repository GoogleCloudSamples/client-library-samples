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

# [START dataproc_v1_workflowtemplateservice_instantiate_inline_workflow_template]
import sys

import google.api_core.exceptions
from google.cloud import dataproc_v1


def instantiate_inline_workflow_template(project_id: str, region_id: str) -> None:
    """Instantiate a Dataproc workflow template inline.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        region_id: The Google Cloud region where the service is located (for example, 'us-central1')
    """
    client = dataproc_v1.WorkflowTemplateServiceClient(
        client_options={"api_endpoint": f"{region_id}-dataproc.googleapis.com:443"}
    )
    parent = f"projects/{project_id}/regions/{region_id}"

    gce_cluster_config = dataproc_v1.GceClusterConfig()
    cluster_config = dataproc_v1.ClusterConfig(
        gce_cluster_config=gce_cluster_config,
    )
    managed_cluster = dataproc_v1.ManagedCluster(
        cluster_name="example-cluster",
        config=cluster_config,
    )
    placement = dataproc_v1.WorkflowTemplatePlacement(
        managed_cluster=managed_cluster,
    )
    spark_job = dataproc_v1.SparkJob(
        main_class="org.apache.spark.examples.SparkPi",
        args=["1000"],
        jar_file_uris=[
            "file:///usr/lib/spark/examples/jars/spark-examples.jar",
        ],
    )
    job = dataproc_v1.OrderedJob(
        step_id="example-spark-job",
        spark_job=spark_job,
    )
    template = dataproc_v1.WorkflowTemplate(
        id="example-workflow-template",
        placement=placement,
        jobs=[job],
    )

    try:
        operation = client.instantiate_inline_workflow_template(
            parent=parent,
            template=template,
        )
        operation.result()
        print(f"Workflow template instantiated: {operation.operation.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to instantiate inline workflow template in project={project_id} region={region_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dataproc_v1_workflowtemplateservice_instantiate_inline_workflow_template]