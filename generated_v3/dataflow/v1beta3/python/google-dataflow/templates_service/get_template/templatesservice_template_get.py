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

# [START dataflow_v1beta3_templatesservice_template_get]
import sys

from google.api_core import exceptions
from google.cloud import dataflow_v1beta3


def get_template(project_id: str, location_id: str, gcs_path: str) -> None:
    """Retrieves metadata for a Cloud Dataflow template.

    Args:
        project_id: The Google Cloud project ID hosting the Dataflow template.
        location_id: The regional endpoint (for example, 'us-central1').
        gcs_path: The Cloud Storage path to the template (for example,
            'gs://example-bucket/templates/example-template').
    """
    client = dataflow_v1beta3.TemplatesServiceClient()

    try:
        request = dataflow_v1beta3.GetTemplateRequest(
            project_id=project_id,
            location=location_id,
            gcs_path=gcs_path,
        )
        response = client.get_template(request=request)
        print(f"Template type: {response.template_type.name}")
        print(f"Template description: {response.metadata.description}")
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to retrieve template project_id={project_id} "
            f"location={location_id} gcs_path={gcs_path}: {error}",
            file=sys.stderr,
        )
        raise
# [END dataflow_v1beta3_templatesservice_template_get]