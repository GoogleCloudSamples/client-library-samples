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

// [START dataform_v1beta1_dataform_compilationresult_create]

import (
	"context"
	"fmt"
	"io"

	dataform "cloud.google.com/go/dataform/apiv1beta1"
	dataformpb "cloud.google.com/go/dataform/apiv1beta1/dataformpb"
)

// createCompilationResult creates a new Dataform compilation result for the specified repository.
func createCompilationResult(ctx context.Context, w io.Writer, projectID string, locationID string, repositoryID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/repositories/%s", projectID, locationID, repositoryID)
	compilationResult := &dataformpb.CompilationResult{
		Source: &dataformpb.CompilationResult_GitCommitish{
			GitCommitish: "main",
		},
	}

	client, err := dataform.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &dataformpb.CreateCompilationResultRequest{
		Parent:            parent,
		CompilationResult: compilationResult,
	}

	resp, err := client.CreateCompilationResult(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateCompilationResult failed: %w", err)
	}

	fmt.Fprintf(w, "Created compilation result: %s\n", resp.GetName())
	return nil
}

// [END dataform_v1beta1_dataform_compilationresult_create]