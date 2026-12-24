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

# [START composer_v1beta1_environments_restart_web_server]
import sys

import google.api_core.exceptions
from google.api_core import protobuf_helpers
from google.cloud.orchestration.airflow import service_v1
from google.cloud.orchestration.airflow import service_v1beta1

client = service_v1beta1.EnvironmentsClient()


def restart_web_server(project_id: str, location_id: str, environment_id: str) -> None:
    """Restart the Airflow web server for a Cloud Composer environment.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region hosting the Cloud Composer environment (for example, 'us-central1').
        environment_id: The caller-chosen ID of the Cloud Composer environment. Must start with a lowercase letter followed by up to 63 lowercase letters, numbers, or hyphens, and cannot end with a hyphen.
    """
    name = f"projects/{project_id}/locations/{location_id}/environments/{environment_id}"

    try:
        request = service_v1beta1.RestartWebServerRequest(name=name)
        operation = client.restart_web_server(request=request)
        print("Waiting for web server restart operation to complete...")
        response = operation.result()
    except TypeError:
        if (
            not operation.operation.HasField("response")
            or operation.operation.response.TypeName()
            != "google.cloud.orchestration.airflow.service.v1.Environment"
        ):
            print(
                f"error: unexpected response type for project={project_id} "
                f"location={location_id} environment={environment_id}",
                file=sys.stderr,
            )
            raise
        response = protobuf_helpers.from_any_pb(
            service_v1.Environment, operation.operation.response
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to restart web server for project={project_id} "
            f"location={location_id} environment={environment_id}: {e}",
            file=sys.stderr,
        )
        raise

    print(f"Resource ID: {response.name}")
    print(f"Creation Date: {response.create_time}")
    print(f"Environment state: {response.state.name}")
    print(f"UUID: {response.uuid}")
# [END composer_v1beta1_environments_restart_web_server]