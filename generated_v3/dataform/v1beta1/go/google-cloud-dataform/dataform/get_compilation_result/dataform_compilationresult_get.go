// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

// [START dataform_v1beta1_dataform_compilationresult_get]

import (
	"context"
	"fmt"
	"io"

	dataform "cloud.google.com/go/dataform/apiv1beta1"
	"cloud.google.com/go/dataform/apiv1beta1/dataformpb"
)

// getCompilationResult retrieves a compilation result from a Dataform repository.
func getCompilationResult(ctx context.Context, w io.Writer, projectID string, locationID string, repositoryID string, compilationResultID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/repositories/%s/compilationResults/%s", projectID, locationID, repositoryID, compilationResultID)

	client, err := dataform.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client for project %q (location: %q): %w", projectID, locationID, err)
	}
	defer client.Close()

	req := &dataformpb.GetCompilationResultRequest{
		Name: name,
	}

	result, err := client.GetCompilationResult(ctx, req)
	if err != nil {
		return fmt.Errorf("getting compilation result %q in repository %q (project: %q, location: %q): %w", compilationResultID, repositoryID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Retrieved compilation result: %s\n", result.GetName())

	return nil
}

// [END dataform_v1beta1_dataform_compilationresult_get]