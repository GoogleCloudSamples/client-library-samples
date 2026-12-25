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

# [START dataflow_v1beta3_flextemplatesservice_launch_flex_template]
import sys

import google.api_core.exceptions
from google.cloud import dataflow_v1beta3


def launch_flex_template(project_id: str, location_id: str) -> None:
    """Launches a Dataflow Flex Template job.

    Args:
        project_id: The ID of the Google Cloud project that the job belongs to.
        location_id: The regional endpoint to which to direct the request (for example, us-central1).
    """
    client = dataflow_v1beta3.FlexTemplatesServiceClient()

    sdk_info = dataflow_v1beta3.SDKInfo(
        language=dataflow_v1beta3.SDKInfo.Language.PYTHON
    )
    container_spec = dataflow_v1beta3.ContainerSpec(
        image="gcr.io/dataflow-templates-base/python311-template-launcher-base:latest",
        sdk_info=sdk_info,
    )
    launch_parameter = dataflow_v1beta3.LaunchFlexTemplateParameter(
        job_name="example-flex-template-job",
        container_spec=container_spec,
    )

    request = dataflow_v1beta3.LaunchFlexTemplateRequest(
        project_id=project_id,
        location=location_id,
        launch_parameter=launch_parameter,
    )

    try:
        response = client.launch_flex_template(request=request)
        print(f"Launched job: {response.job.id}")
    except google.api_core.exceptions.InvalidArgument as e:
        print(
            f"Error: Verify that the job parameters and template specification are valid: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: LaunchFlexTemplate failed for job {launch_parameter.job_name} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dataflow_v1beta3_flextemplatesservice_launch_flex_template]